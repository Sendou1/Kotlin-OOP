private var CheeseAmount : Int = 0
class Mouse(_name:String="The mouse"):Animal(_name) {
    override fun makeASound(){
        squeaks()
    }

    private fun squeaks(){
        println("$animalName squeaks")
    }

    fun StealCheese(x: Int){
        CheeseAmount += x
    }
    fun EatCheese(){
        CheeseAmount -= 1
    }

    fun HowManyCheese(){
        println("There are $CheeseAmount cheeses ")
    }
}