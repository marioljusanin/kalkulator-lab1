package ba.sum.fsre.kalklab1

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private var firstNumber = 0.0
    private var operation = ""
    private var isNewOp = true



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        display = findViewById(R.id.tvDisplay)

        val numbers = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )
        numbers.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                numberPressed((it as Button).text.toString())
            }
        }
        findViewById<Button>(R.id.btnPlus).setOnClickListener { operationPressed("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener {operationPressed("-")}
        findViewById<Button>(R.id.btnMul).setOnClickListener {operationPressed("*")}
        findViewById<Button>(R.id.btnDiv).setOnClickListener{operationPressed("/")}

        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnAC).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnDel).setOnClickListener { deleteLast() }

        findViewById<Button>(R.id.btnDot).setOnClickListener { dotPressed() }


    }

    private fun numberPressed(num: String) {
        if(isNewOp || display.text.toString() == "0") display.text = num
        else display.text = display.text.toString() + num
        isNewOp = false
    }

    private fun operationPressed(op: String){
        firstNumber = display.text.toString().toDouble()
        operation = op
        isNewOp = true
    }

    private fun calculateResult(){
        val second = display.text.toString().toDouble()

        val result = when(operation){
            "+" -> firstNumber + second
            "-" -> firstNumber - second
            "*" -> firstNumber * second
            "/" -> if(second != 0.0 ) firstNumber / second else return showError()
            else -> return
        }
        display.text = result.toString()
        isNewOp = true

    }

    private fun clearAll() {
        display.text = "0"
        firstNumber = 0.0
        operation = ""
        isNewOp = true
    }
    private fun deleteLast() {
        val txt = display.text.toString()
        display.text = if(txt.length > 1) txt.dropLast(1) else "0"

    }
    private fun dotPressed() {
        val current = display.text.toString()


        if (isNewOp || current == "Error") {
            display.text = "0."
            isNewOp = false
            return
        }

        if (!current.contains(".")) {
            display.text = current + "."
        }
    }

    private fun showError(){
        display.text = "Error"
        isNewOp = true
    }
}