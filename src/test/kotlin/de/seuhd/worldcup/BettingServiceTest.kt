package de.seuhd.worldcup

import kotlin.test.BeforeTest
import kotlin.test.Test

class BettingServiceTest {

    private fun match(id: Int, home: String, away: String, hs: Int?, aws: Int?) =
        Match(
            matchId = id,
            round = "Matchday 1",
            date = "2026-06-01",
            homeTeam = home,
            awayTeam = away,
            homeScore = hs,
            awayScore = aws,
            ground = "Test Stadium"
        )

    @BeforeTest
    fun resetBets() {
        BettingService.clear()
    }

    // ── evaluateBonus ──────────────────────────────────────────────────────────

    @Test
    fun `evaluateBonus awards 3 points for an exact score prediction`() {
        val matches = listOf(match(1, "AAA", "BBB", 2, 1))
        BettingService.placeBet(Bet(1, Prediction.HOME_WIN,  2, 1))
        kotlin.test.assertEquals(3, BettingService.evaluateBonus(matches))
    }

    @Test
    fun `evaluateBonus awards 1 point for correct outcome without exact score`() {
        val matches = listOf(match(1, "AAA", "BBB", 2, 1))
        BettingService.placeBet(Bet(1, Prediction.HOME_WIN,  1, 0))
        kotlin.test.assertEquals(1, BettingService.evaluateBonus(matches))
    }

    @Test
    fun `evaluateBonus awards 0 points for a wrong prediction`() {
        val matches = listOf(match(1, "AAA", "BBB", 2, 1))
        BettingService.placeBet(Bet(1, Prediction.AWAY_WIN,  0, 1))
        kotlin.test.assertEquals(0, BettingService.evaluateBonus(matches))
    }

    @Test
    fun `evaluateBonus ignores unplayed matches`() {
        val matches = listOf(match(1, "AAA", "BBB", null, null))
        BettingService.placeBet(Bet(1, Prediction.HOME_WIN,  2, 1))
        kotlin.test.assertEquals(0, BettingService.evaluateBonus(matches))
    }

    // ── removeBet ─────────────────────────────────────────────────────────────

    @Test
    fun `removeBet removes an existing bet so it no longer affects evaluation`() {
        val matches = listOf(match(1, "AAA", "BBB", 2, 1))
        BettingService.placeBet(Bet(1, Prediction.HOME_WIN))
        BettingService.removeBet(1)
        kotlin.test.assertEquals(0, BettingService.evaluate(matches).evaluated)
    }

    @Test
    fun `removeBet does nothing when no bet exists for that matchId`() {
        BettingService.removeBet(999)
    }

    // ── changeBet ─────────────────────────────────────────────────────────────

    @Test
    fun `changeBet updates the prediction for an existing bet`() {
        val matches = listOf(match(1, "AAA", "BBB", 2, 1))
        BettingService.placeBet(Bet(1, Prediction.HOME_WIN))
        BettingService.changeBet(Bet(1, Prediction.AWAY_WIN))
        kotlin.test.assertEquals(0, BettingService.evaluate(matches).correct)
    }

    @Test
    fun `changeBet throws when no bet exists for that matchId`() {
        org.junit.jupiter.api.assertThrows<IllegalArgumentException> {
            BettingService.changeBet(Bet(999, Prediction.HOME_WIN))
        }
    }
}