package example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    data class Question(
        val question: String,
        val options: List<String>,
        val answer: Int
    )

    private lateinit var questionText: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var nextButton: Button

    private var currentQuestionIndex = 0
    private var score = 0

    private val questions = listOf(

        Question(
            "What is the capital of India?",
            listOf("Delhi", "Mumbai", "Chennai", "Kolkata"),
            0
        ),

        Question(
            "Which language is used for Android development?",
            listOf("Python", "Kotlin", "C", "PHP"),
            1
        ),

        Question(
            "Which company developed Android?",
            listOf("Apple", "Microsoft", "Google", "IBM"),
            2
        ),

        Question(
            "Which planet is known as Red Planet?",
            listOf("Earth", "Mars", "Jupiter", "Saturn"),
            1
        ),

        Question(
            "Which data structure uses FIFO?",
            listOf("Stack", "Queue", "Array", "Tree"),
            1
        ),

        Question(
            "HTML stands for?",
            listOf("Hyper Trainer Marking Language", "Hyper Text Markup Language", "High Text Markup Language", "None"),
            1
        ),

        Question(
            "Which is not a programming language?",
            listOf("Python", "Java", "HTML", "Kotlin"),
            2
        ),

        Question(
            "Android apps run on?",
            listOf("JVM", "Dalvik/ART", "Python", "Node"),
            1
        ),

        Question(
            "Which layout is most flexible in Android?",
            listOf("LinearLayout", "FrameLayout", "ConstraintLayout", "TableLayout"),
            2
        ),

        Question(
            "Which keyword creates a class in Kotlin?",
            listOf("define", "class", "object", "create"),
            1
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        questionText = findViewById(R.id.questionText)
        radioGroup = findViewById(R.id.radioGroup)
        nextButton = findViewById(R.id.nextButton)

        showQuestion()

        nextButton.setOnClickListener {

            val selectedId = radioGroup.checkedRadioButtonId

            if (selectedId != -1) {

                val radioButton = findViewById<RadioButton>(selectedId)
                val answerIndex = radioGroup.indexOfChild(radioButton)

                if (answerIndex == questions[currentQuestionIndex].answer) {
                    score++
                }

                currentQuestionIndex++

                if (currentQuestionIndex < questions.size) {

                    showQuestion()

                } else {

                    val intent = Intent(this, ResultActivity::class.java)
                    intent.putExtra("SCORE", score)
                    intent.putExtra("TOTAL", questions.size)
                    startActivity(intent)
                    finish()
                }

            }
        }
    }

    private fun showQuestion() {

        val question = questions[currentQuestionIndex]

        questionText.text = question.question

        radioGroup.removeAllViews()

        for (option in question.options) {

            val radioButton = RadioButton(this)
            radioButton.text = option
            radioGroup.addView(radioButton)

        }

    }
}