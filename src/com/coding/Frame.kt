package com.coding

import javax.swing.JFrame

class Frame : JFrame {
    constructor() : super("App") {
        setSize(400, 400)
        setLocationRelativeTo(null)
        defaultCloseOperation = EXIT_ON_CLOSE
        contentPane = WindowScreen()
        pack()
        isVisible = true
    }
}