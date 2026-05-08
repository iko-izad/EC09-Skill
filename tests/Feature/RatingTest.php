<?php

namespace Tests\Feature;

use App\Models\User;
use App\Models\Formation;
use App\Models\Rating;
use Illuminate\Foundation\Testing\RefreshDatabase;
use Tests\TestCase;

class RatingTest extends TestCase
{
    use RefreshDatabase;

    /** @test */
    public function apprenant_inscrit_peut_noter_formation()
    {
        $user = User::factory()->create();
        $formation = Formation::factory()->create();

        // Simuler inscription de l'apprenant
        $formation->users()->attach($user->id);

        $response = $this->actingAs($user)
            ->postJson("/api/formations/{$formation->id}/noter", [
                'note' => 4,
                'commentaire' => 'Très bonne formation'
            ]);

        $response->assertStatus(201);
        $this->assertDatabaseHas('ratings', [
            'user_id' => $user->id,
            'formation_id' => $formation->id,
            'note' => 4
        ]);
    }

    /** @test */
    public function apprenant_ne_peut_pas_noter_deux_fois()
    {
        $user = User::factory()->create();
        $formation = Formation::factory()->create();
        $formation->users()->attach($user->id);

        Rating::create([
            'user_id' => $user->id,
            'formation_id' => $formation->id,
            'note' => 5,
            'commentaire' => 'Excellent'
        ]);

        $response = $this->actingAs($user)
            ->postJson("/api/formations/{$formation->id}/noter", [
                'note' => 3,
                'commentaire' => 'Deuxième essai'
            ]);

        $response->assertStatus(400);
    }

    /** @test */
    public function apprenant_non_inscrit_ne_peut_pas_noter()
    {
        $user = User::factory()->create();
        $formation = Formation::factory()->create();

        $response = $this->actingAs($user)
            ->postJson("/api/formations/{$formation->id}/noter", [
                'note' => 4,
                'commentaire' => 'Je tente sans inscription'
            ]);

        $response->assertStatus(403);
    }

    /** @test */
    public function note_moyenne_et_nombre_avis_sont_dans_get()
    {
        $formation = Formation::factory()->create();
        $user1 = User::factory()->create();
        $user2 = User::factory()->create();

        $formation->users()->attach([$user1->id, $user2->id]);

        Rating::create([
            'user_id' => $user1->id,
            'formation_id' => $formation->id,
            'note' => 4,
            'commentaire' => 'Bien'
        ]);

        Rating::create([
            'user_id' => $user2->id,
            'formation_id' => $formation->id,
            'note' => 2,
            'commentaire' => 'Moyen'
        ]);

        $response = $this->getJson("/api/formations/{$formation->id}");

        $response->assertStatus(200)
                 ->assertJsonFragment([
                     'note_moyenne' => 3.0,
                     'nombre_avis' => 2
                 ]);
    }
}
