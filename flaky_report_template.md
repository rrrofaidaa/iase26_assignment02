# Flaky Test Report

**Name:** Abdalla, Rofida

&#x20;     Valijonova , Angelina

## Flaky Test 1

**Test name:** de.seuhde.worldcup.WorldCupTest#standings are stable when multiple teams tie on all criteria



**Root cause:**

When alpha and 	beta have the same number of points, goal scores and differences, the test calculates league standings. Since theres a tie, the sorting order of the teams are non deterministic but in the original test it expects alpha to come before beta, therefore it fails when beta comes first.



**Fix:**

Changed assertion to a set based check, somit checks for alpha and beta at the top two positions regardless of the order(Gamma is still in the third position)

## Flaky Test 2

**Test name:** de.seuhde.worldcup.FileBettingServiceTest#fresh service has no bets



**Root cause:** 

they run from a random order due to @TestMethodOrder."save bets to te shared file" and "fresh service has no bets" both share SHARED\_BET\_FILE . if saving test runs first then it leaves 3 bets in the file and when fresh service runs next it reads three bets and fails due to the shared state.



**Fix:**

@BeforeTest deletes SHARED\_BET\_FILE before each test runs



## Flaky Test 3

**Test name:** de.seuhd.worldcup.FileBettingServiceTest#test file betting with threads



**Root cause:**

Race conditions



**Fix:**

**Synchronization**



## Flaky Test 4

**Test name:** de.seuhd.worldcup.WorldCupTest#load json from network



**Root cause:**

**@Timeout(value = 300, unit = TimeUnit.MILLISECONDS. if it takes longer than 300ms  the test fails.**



**Fix:**

**increase the timeout threshold**



## Flaky Test 5

**Test name:** de.seuhd.worldcup.WorldCupTest#evaluate returns zero when no bets are placed



**Root cause:**

shared mutable state BettingService.



**Fix:**

**isolated statw handling to make sure BettigService is completely empty**

