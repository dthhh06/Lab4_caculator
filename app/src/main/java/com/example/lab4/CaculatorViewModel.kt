package com.example.lab4

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import org.mozilla.javascript.Context
import org.mozilla.javascript.Scriptable

class CaculatorViewModel : ViewModel() {

    private val _equationText = MutableLiveData("")
    val equationText: LiveData<String> = _equationText

    private val _resultText = MutableLiveData("0")
    val resultText: LiveData<String> = _resultText

    fun onButtonClick(btn: String) {

        Log.i("Clicked Button", btn)

        val current = _equationText.value ?: ""

        when (btn) {

            "AC" -> {
                _equationText.value = ""
                _resultText.value = "0"
                return
            }

            "C" -> {
                if (current.isNotEmpty()) {
                    _equationText.value = current.substring(0, current.length - 1)
                }
                return
            }

            "=" -> {
                _equationText.value = _resultText.value
                return
            }

            else -> {
                _equationText.value = current + btn
            }
        }

        try {
            _resultText.value = calculateResult(_equationText.value!!)
        } catch (_: Exception) {
        }
    }

    fun calculateResult(equation: String): String {

        val context: Context = Context.enter()
        context.optimizationLevel = -1

        val scriptable: Scriptable = context.initStandardObjects()

        var finalResult =
            context.evaluateString(scriptable, equation, "Javascript", 1, null).toString()

        if (finalResult.endsWith(".0")) {
            finalResult = finalResult.replace(".0", "")
        }

        return finalResult
    }
}