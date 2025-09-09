package pro.kotlin.rock_paper_scissors

fun main()
{
    while(true) {
        // init vars
        var choicePC = ""
        var choicePlayer = ""

        // input: player move
        println("Rock, paper or scissors? Enter your choice below:")
        choicePlayer = readln()

        // RNG: system move
        val randomNumber = (0..2).random()  // range [0..2]
        val list = listOf("rock", "paper", "scissors")
        choicePC = list.elementAt(index = randomNumber)

        // validate + run match
        if(choicePlayer == "rock" || choicePlayer == "paper" || choicePlayer == "scissors")
        {
            println(
                winCheck(
                    playerOne = choicePlayer,
                    playerTwo = choicePC
                )
                        + " Your opponent has chosen: $choicePC"
            )
        }
        else
        {
            // wrong input
            println("Invalid input")
        }

    }
}

// match logic: define winner
fun winCheck(playerOne: String, playerTwo: String): String  // scissors < rock < paper < scissors
{
    return when
    {
        playerOne == playerTwo -> "It's a TIE"

        playerOne == "rock" && playerTwo == "scissors" -> "You Won!"
        playerOne == "paper" && playerTwo == "rock" -> "You Won!"
        playerOne == "scissors" && playerTwo == "paper" -> "You Won!"

        playerTwo == "rock" && playerOne == "scissors" -> "Sorry, you Lost.."
        playerTwo == "paper" && playerOne == "rock" -> "Sorry, you Lost.."
        playerTwo == "scissors" && playerOne == "paper" -> "Sorry, you Lost.."

        else -> "Invalid input"
    }
}
