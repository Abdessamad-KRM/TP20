package com.example.tp20

/**
 * Affiche un message de salutation
 *
 * Cette fonction salue une personne. Si aucun nom n'est fourni,
 * elle utilise "Inconnu" par défaut.
 *
 * @param nom Le nom de la personne à saluer (optionnel, défaut: "Inconnu")
 * @return Un message de salutation personnalisé
 */
fun saluer(nom: String = "Inconnu"): String {
    return "Bonjour, $nom !"
}
