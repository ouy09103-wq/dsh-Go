package io.github.ouy09103.dsh_go_root.phone

// Compile-only signatures for DiagnosticsTool. The exporter reads its real catalog constants,
// without pulling the MCP server and Android driver dependencies into a desktop JVM run.
class PhoneCaller
class ToolOutput(val text: String, val isError: Boolean = false)

fun main(excluded: Array<String>) {
    print(Json.write(PhoneToolCatalog.listJson().filterNot { it["name"] in excluded }))
}
