package org.eclipse.jakarta.hello

import jakarta.annotation.PostConstruct
import jakarta.faces.application.FacesMessage
import jakarta.faces.context.FacesContext
import jakarta.faces.view.ViewScoped
import jakarta.inject.Inject
import jakarta.inject.Named
import java.io.Serializable
import java.util.ArrayList

@Named("bean")
@ViewScoped
class Anagram : Serializable {
    private var word: String? = null

    private var anagram: String? = null

    @Inject
    private lateinit var injected: Injected

    @PostConstruct
    fun init() {
        injected.hello()
    }

    fun addMessage(severity: FacesMessage.Severity?, summary: String?, detail: String?) {
        FacesContext.getCurrentInstance().addMessage(null, FacesMessage(severity, summary, detail))
    }

    fun generateAnagram() {
        val characters: MutableList<Char?> = ArrayList<Char?>()
        for (c in word?.toCharArray() ?: "".toCharArray()) {
            characters.add(c)
        }
        val output = StringBuilder(word?.length ?: 0)
        while (!characters.isEmpty()) {
            val randPicker = (Math.random() * characters.size).toInt()
            output.append(characters.removeAt(randPicker))
        }
        this.anagram = output.toString()
        addMessage(FacesMessage.SEVERITY_INFO, "Info Message", "Anagram generated!")
    }

    fun getAnagram(): String? {
        return anagram
    }

    fun setAnagram(anagram: String?) {
        this.anagram = anagram
    }

    fun getWord(): String {
        return word ?: ""
    }

    fun setWord(word: String) {
        this.word = word
    }
}