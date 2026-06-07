//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val dog0:Animal = Dog("Hachiko")
    val cat0:Animal = Cat("Tom")
    val mouse:Mouse = Mouse("Jerry")
    moveAndMakeASound(dog0)
    moveAndMakeASound(cat0)

    moveAndMakeASound(mouse)
    mouse.StealCheese(3)

    mouse.EatCheese()
    mouse.HowManyCheese()

}

fun moveAndMakeASound(animal:Animal){
    animal.move("forward")
    animal.makeASound()
}