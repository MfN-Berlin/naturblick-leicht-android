/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig

data class TextBlock(
    val title: String? = null,
    val subtitle: String? = null,
    val paragraphs: List<List<AnnotatedString>> = emptyList()
) {
    val ttsText: String
        get() = buildString {
            title?.let { appendLine(it) }
            subtitle?.let { appendLine(it) }
            paragraphs.flatten().forEach { appendLine(it.text) }
        }
}

class TextBlockBuilder {
    private val paragraphs = mutableListOf<MutableList<AnnotatedString>>(mutableListOf())

    fun line(text: String) {
        paragraphs.last().add(AnnotatedString(text))
    }

    fun line(builder: AnnotatedString.Builder.() -> Unit) {
        paragraphs.last().add(buildAnnotatedString(builder))
    }

    fun lineWithBold(prefix: String, bold: String, postfix: String) = line {
        append("$prefix ")
        boldAppend(bold)
        append(" $postfix")
    }

    fun paragraph() {
        if (paragraphs.last().isNotEmpty()) {
            paragraphs.add(mutableListOf())
        }
    }

    fun build(title: String?, subtitle: String?) =
        TextBlock(title, subtitle, paragraphs.filter { it.isNotEmpty() })
}

fun textBlock(
    title: String? = null,
    subtitle: String? = null,
    content: TextBlockBuilder.() -> Unit = {}
): TextBlock = TextBlockBuilder().apply(content).build(title, subtitle)

val List<TextBlock>.ttsText: String
    get() = joinToString("") { it.ttsText }

@Composable
fun TextBlock(
    block: TextBlock,
    modifier: Modifier = Modifier,
    additionalContent: @Composable ColumnScope.() -> Unit = {}
) {
    val layoutConfig = LocalLayoutConfig.current
    val topPadding = when {
        block.title != null -> layoutConfig.doublePadding
        block.subtitle != null -> layoutConfig.defaultPadding
        else -> 0.dp
    }
    Column(
        modifier = modifier.padding(top = topPadding),
        verticalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding)
    ) {
        block.title?.let {
            HeadlineSmall(it, modifier = Modifier.semantics { heading() })
        }
        block.subtitle?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.semantics { heading() }
            )
        }
        if (block.paragraphs.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)) {
                block.paragraphs.forEach { lines ->
                    EasyText(lines.joinLines())
                }
            }
        }
        additionalContent()
    }
}

@Composable
fun TextBlocks(blocks: List<TextBlock>) {
    blocks.forEach { TextBlock(it) }
}

private fun List<AnnotatedString>.joinLines(): AnnotatedString = buildAnnotatedString {
    this@joinLines.forEachIndexed { index, line ->
        if (index > 0) appendLine()
        append(line)
    }
}
