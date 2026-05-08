<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration
{
    /**
     * Run the migrations.
     */
public function up()
{
    Schema::create('ratings', function (Blueprint $table) {
        $table->id();
        $table->foreignId('user_id')->constrained()->onDelete('cascade');
        $table->foreignId('formation_id')->constrained()->onDelete('cascade');
        $table->integer('note'); // entre 1 et 5
        $table->string('commentaire')->nullable();
        $table->timestamps();

        $table->unique(['user_id', 'formation_id']); // un seul avis par apprenant
    });
}

public function down()
{
    Schema::dropIfExists('ratings');
}

};
