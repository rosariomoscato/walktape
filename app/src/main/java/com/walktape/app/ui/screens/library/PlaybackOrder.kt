package com.walktape.app.ui.screens.library

import kotlin.random.Random

internal fun <T> playbackOrder(
    items: List<T>,
    randomOrder: Boolean,
    random: Random = Random.Default,
): List<T> = if (randomOrder) items.shuffled(random) else items
