package com.example.tp20

/**
 * Représente une personne avec son nom et son âge
 *
 * Cette classe stocke les informations de base d'une personne.
 *
 * @property nom Le nom de la personne
 * @property age L'âge de la personne en années
 */
class ex2(val nom: String, val age: Int) {

    /**
     * Affiche les informations de la personne
     */
    fun afficher() {
        println("Nom : $nom")
        println("Âge : $age ans")
    }
}
