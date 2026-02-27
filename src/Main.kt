
//Définir la fonction getPoints avec une logique conditionnelle
/*fun getPoints(basePoints: Int, boost: Int): Int {
    if (boost <= 0) {
        println("Aucun boost actif, aucun point ajouté.")
        return 0
    }
    return basePoints * boost
}
*/
fun getPoints(basePoints: Int, boost: Int): Int {
    val total = basePoints * boost
    println("Points calculés : $basePoints * $boost = $total")
    return total
}
fun main() {


    //Création du squelette de l’application
    var s = 0
    println("Score initial : $s")

    s += getPoints(10, 1)
    println("Score après 1ère action : $s")

    s += getPoints(20, 2)
    println("Score après 2ème action : $s")

    s += getPoints(-10, 1)
    println("Score final : $s")
}