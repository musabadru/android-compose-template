
package com.t8rin.imagetoolbox.core.ui.utils.helper

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.util.fastRoundToInt

@Composable
fun Dp.toSp(): TextUnit = with(LocalDensity.current) { toSp() }

@Composable
fun Dp.toPx(): Float = with(LocalDensity.current) { toPx() }

@Composable
fun Dp.roundToPx(): Int = toPx().fastRoundToInt()

@Composable
fun TextUnit.toPx(): Float = with(LocalDensity.current) { toPx() }

@Composable
fun TextUnit.roundToPx(): Int = toPx().fastRoundToInt()

@Composable
fun Int.toDp(): Dp = with(LocalDensity.current) { toDp() }

@Composable
fun Int.toSp(): TextUnit = toDp().toSp()

@Composable
fun Float.toDp(): Dp = with(LocalDensity.current) { toDp() }

@Composable
fun Float.toSp(): TextUnit = toDp().toSp()