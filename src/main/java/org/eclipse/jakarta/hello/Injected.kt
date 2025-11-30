package org.eclipse.jakarta.hello

import jakarta.faces.view.ViewScoped
import jakarta.inject.Named
import java.io.Serializable

@Named
@ViewScoped
class Injected : Serializable {
    fun hello() {
        println("hello")
    }
}