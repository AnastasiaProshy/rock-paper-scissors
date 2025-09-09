package pro.kotlin.rock_paper_scissors

fun main()
{
    while(true)
    {
        // init vars
        var choicePC = ""
        var choicePlayer = ""

        // input: player move
        println("Rock, paper or scissors? Enter your choice below:")
        choicePlayer = readln().lowercase()

        // validate player input + run match
        while (choicePlayer == "rock" || choicePlayer == "paper" || choicePlayer == "scissors")
        {
            // RNG: system move
            val randomNumber = (1..3).random()  // range [1..3]

            // map RNG to move
            when (randomNumber) {
                1 -> choicePC = "rock"
                2 -> choicePC = "paper"
                3 -> choicePC = "scissors"
            }

            println(choicePC)

            // win conditions
            val winner = when {
                choicePlayer == choicePC -> "Tie"
                choicePlayer == "rock" && choicePC == "scissors" -> "Player"
                choicePlayer == "paper" && choicePC == "rock" -> "Player"
                choicePlayer == "scissors" && choicePC == "paper" -> "Player"
                else -> "Computer"
            }

            // output result
            if (winner == "Tie") {
                println("It's a tie!")
            } else {
                println("$winner won!")
            }

            // loop restart
            println("Try again! Rock, paper or scissors? Enter your choice below:")
            readln()
        }

        // invalid input -> restart
        println("Try again!")
    }
}
