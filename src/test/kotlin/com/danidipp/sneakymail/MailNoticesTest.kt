package com.danidipp.sneakymail

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.event.ClickEvent
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer
import kotlin.test.Test
import kotlin.test.assertEquals

class MailNoticesTest {
    @Test
    fun `the chat line shows the count and opens the mail`() {
        val line = MailNotices.unreadLine(3)
        val plain = PlainTextComponentSerializer.plainText()
        assertEquals("You have 3 unread mail!", plain.serialize(line))
        assertEquals(ClickEvent.runCommand("/mail"), line.clickEvent())
        assertEquals("<<Click to open your mail!>>", plain.serialize(line.hoverEvent()!!.value() as Component))
    }
}
