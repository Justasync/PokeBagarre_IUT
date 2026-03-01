package com.montaury.pokebagarre.metier;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
// C'est cette ligne qui est très importante pour utiliser la fixture de ton projet :
import static com.montaury.pokebagarre.fixtures.ConstructeurDePokemon.unPokemon;

/**
 * Classe de tests pour la méthode estVainqueurContre de la classe Pokemon.
 * 
 * Scénarios testés :
 * 1. Le Pokémon avec la meilleure attaque gagne.
 * 2. Le Pokémon avec la moins bonne attaque perd.
 * 3. Si l'attaque est égale, le Pokémon avec la meilleure défense gagne.
 * 4. Si l'attaque est égale, le Pokémon avec la moins bonne défense perd.
 * 5. Si l'attaque et la défense sont égales, le premier Pokémon renseigné gagne.
 */
class PokemonTests {

    @Test
    void devrait_etre_vainqueur_s_il_a_une_meilleure_attaque() {
        // Given
        Pokemon pokemon1 = unPokemon().avecAttaque(100).construire();
        Pokemon pokemon2 = unPokemon().avecAttaque(50).construire();

        // When
        boolean estVainqueur = pokemon1.estVainqueurContre(pokemon2);

        // Then
        assertThat(estVainqueur).isTrue();
    }

    @Test
    void devrait_perdre_s_il_a_une_moins_bonne_attaque() {
        // Given
        Pokemon pokemon1 = unPokemon().avecAttaque(50).construire();
        Pokemon pokemon2 = unPokemon().avecAttaque(100).construire();

        // When
        boolean estVainqueur = pokemon1.estVainqueurContre(pokemon2);

        // Then
        assertThat(estVainqueur).isFalse();
    }

    @Test
    void devrait_etre_vainqueur_s_il_a_la_meme_attaque_mais_une_meilleure_defense() {
        // Given
        Pokemon pokemon1 = unPokemon().avecAttaque(100).avecDefense(100).construire();
        Pokemon pokemon2 = unPokemon().avecAttaque(100).avecDefense(50).construire();

        // When
        boolean estVainqueur = pokemon1.estVainqueurContre(pokemon2);

        // Then
        assertThat(estVainqueur).isTrue();
    }

    @Test
    void devrait_perdre_s_il_a_la_meme_attaque_mais_une_moins_bonne_defense() {
        // Given
        Pokemon pokemon1 = unPokemon().avecAttaque(100).avecDefense(50).construire();
        Pokemon pokemon2 = unPokemon().avecAttaque(100).avecDefense(100).construire();

        // When
        boolean estVainqueur = pokemon1.estVainqueurContre(pokemon2);

        // THEN
        assertThat(estVainqueur).isFalse();
    }

    @Test
    void devrait_etre_vainqueur_s_il_a_la_meme_attaque_et_la_meme_defense_car_il_est_le_premier() {
        // Given
        Pokemon pokemon1 = unPokemon().avecAttaque(100).avecDefense(100).construire();
        Pokemon pokemon2 = unPokemon().avecAttaque(100).avecDefense(100).construire();

        // When
        boolean estVainqueur = pokemon1.estVainqueurContre(pokemon2);

        // Then
        assertThat(estVainqueur).isTrue();
    }
}