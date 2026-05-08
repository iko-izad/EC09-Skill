<?php

namespace Database\Seeders;

use Illuminate\Database\Seeder;
use App\Models\User;
use App\Models\Formation;
use App\Models\Rating;

class DatabaseSeeder extends Seeder
{
    public function run(): void
    {
        // Créer quelques utilisateurs et formations
        $users = User::factory()->count(3)->create();
        $formations = Formation::factory()->count(2)->create();

        // Attacher les utilisateurs aux formations
        foreach ($formations as $formation) {
            $formation->users()->attach($users->pluck('id')->toArray());
        }

        // Créer des ratings de test
        Rating::create([
            'user_id' => $users[0]->id,
            'formation_id' => $formations[0]->id,
            'note' => 4,
            'commentaire' => 'Très bonne formation'
        ]);

        Rating::create([
            'user_id' => $users[1]->id,
            'formation_id' => $formations[0]->id,
            'note' => 2,
            'commentaire' => 'Peut mieux faire'
        ]);
    }
}
