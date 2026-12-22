package com.danidipp.sneakymail

import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer
import kotlin.test.Test
import kotlin.test.assertEquals

class MailNoteTest {
    private fun plain(note: String, expand: (String) -> String) =
        MailNote.lore(note, expand).map(PlainTextComponentSerializer.plainText()::serialize)

    @Test
    fun `papi tags are filled in and other text stays as written`() {
        val expand = { text: String -> if (text == "%server_online%") "27" else text }
        assertEquals(
            listOf("1x Raffle, 50% off %server_online%", "For all 27 players", "%unknown_name%"),
            plain("1x Raffle, 50% off %server_online%\r\nFor all <gold><papi:server_online></gold> players\n<papi:unknown_name>", expand),
        )
    }

    @Test
    fun `a placeholder's colour codes and tags can't break the note`() {
        assertEquals(listOf("Hi <red>Bob!"), plain("Hi <papi:player_name>!") { "§a§x§f§f§0§0§0§0<red>Bob" })
    }
}
