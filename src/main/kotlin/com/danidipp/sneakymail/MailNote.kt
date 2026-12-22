package com.danidipp.sneakymail

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.TextDecoration
import net.kyori.adventure.text.minimessage.MiniMessage
import net.kyori.adventure.text.minimessage.tag.Tag
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer

/** A mail's note as item lore: MiniMessage plus `<papi:name>`, the PlaceholderAPI placeholder `%name%`. */
object MailNote {
    private val legacy = LegacyComponentSerializer.builder().hexColors().useUnusualXRepeatedCharacterHexFormat().build()

    /** One component per line of [note]; [expand] fills in `%name%` for the player reading it. */
    fun lore(note: String, expand: (String) -> String): List<Component> {
        // Inserted as a component, because MiniMessage throws on the § codes many placeholders return.
        val papi = TagResolver.resolver("papi") { args, _ ->
            val name = args.popOr("<papi> needs a placeholder name").value()
            Tag.selfClosingInserting(legacy.deserialize(expand("%$name%")))
        }
        return note.replace("\r\n", "\n").split('\n').map { line ->
            MiniMessage.miniMessage().deserialize(line, papi)
                .colorIfAbsent(NamedTextColor.GRAY)
                .decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE)
        }
    }
}
