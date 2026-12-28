package com.chemai.learn.domain.curriculum

/**
 * Resolves prerequisites from a directed graph of conceptual keys
 * (e.g. "atomic-structure" -> ["particulate"]). Pure and reusable across the
 * curriculum regardless of the concrete content type.
 */
object PrerequisiteResolver {

    /** Direct prerequisites declared for [target]. */
    fun directPrerequisites(target: String, graph: Map<String, List<String>>): List<String> =
        graph[target].orEmpty()

    /** All transitive prerequisites of [target] (target itself excluded). */
    fun allPrerequisites(target: String, graph: Map<String, List<String>>): List<String> {
        val collected = LinkedHashSet<String>()
        fun visit(key: String) {
            graph[key].orEmpty().forEach { parent ->
                if (collected.add(parent)) visit(parent)
            }
        }
        visit(target)
        collected.remove(target)
        return collected.toList()
    }

    /**
     * A concrete learning path that ends at [target]: prerequisites first, in a
     * dependency-respecting order (topological, stable by declaration order).
     */
    fun learningPath(target: String, graph: Map<String, List<String>>): List<String> {
        val order = ArrayList<String>()
        val visited = HashSet<String>()
        fun visit(key: String) {
            if (!visited.add(key)) return
            graph[key].orEmpty().forEach { visit(it) }
            order.add(key)
        }
        visit(target)
        return order
    }

    /** The keys recommended for a diagnostic before starting [target]. */
    fun diagnosticKeys(target: String, graph: Map<String, List<String>>): List<String> =
        directPrerequisites(target, graph).filter { graph.containsKey(it) || true }
}
