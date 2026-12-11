package io.github.ouy09103.dsh_go_root.phone.a11y

/** Keep the UTF-16 budget without splitting an existing surrogate pair. */
internal fun screenTextPrefix(text: String, limit: Int): String {
    if (text.length <= limit) return text
    val splitsPair = limit > 0 && text[limit - 1].isHighSurrogate() && text[limit].isLowSurrogate()
    return text.take(if (splitsPair) limit - 1 else limit)
}
