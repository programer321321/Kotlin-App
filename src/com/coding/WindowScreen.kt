package com.coding

import java.awt.Color
import java.awt.Dimension
import javax.swing.JPanel

class WindowScreen : JPanel {
    constructor() : super() {
        preferredSize = Dimension(400, 400)
        setBackground(Color.BLACK)
    }
}