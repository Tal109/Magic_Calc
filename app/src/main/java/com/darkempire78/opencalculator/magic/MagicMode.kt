// Version: 1.9
// Date: 2025-08-24 14:05 IDT
package com.darkempire78.opencalculator.magic

import java.math.BigDecimal

object MagicMode {
    var armed = false
        private set
    private var targetStr = ""
    private var fakeStr = ""
    private var i = 0

    fun arm(currentResultText: String, targetFromPrefs: String) {
        val curNum = currentResultText.replace(",", "").ifBlank { "0" }.toBigDecimalOrNull() ?: BigDecimal.ZERO
        val tgtNum = targetFromPrefs.replace(",", "").ifBlank { "0" }.toBigDecimalOrNull() ?: BigDecimal.ZERO
        val diff = tgtNum - curNum
        fakeStr = diff.stripTrailingZeros().toPlainString()
        targetStr = tgtNum.stripTrailingZeros().toPlainString()
        i = 0
        armed = true
    }

    fun disarm() { armed = false; i = 0; fakeStr = ""; targetStr = "" }

    /** Return the next single char to emit, or null if finished. */
    fun nextCharOrNull(): String? {
        if (!armed) return null
        if (i >= fakeStr.length) return null
        val ch = fakeStr[i].toString()
        i++
        return ch
    }

    fun isDone(): Boolean = armed && (i >= fakeStr.length)

    fun fullTarget(): String = targetStr
}
