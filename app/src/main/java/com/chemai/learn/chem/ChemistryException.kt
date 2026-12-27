package com.chemai.learn.chem

/**
 * Thrown by the offline chemistry engine when input is invalid or a requested
 * calculation cannot be completed. The [message] is written to be shown
 * directly to the learner (ported verbatim from the original ChemAI logic).
 */
class ChemistryException(message: String) : IllegalArgumentException(message)
