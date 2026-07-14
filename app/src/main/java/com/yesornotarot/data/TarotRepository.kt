package com.yesornotarot.data

import com.yesornotarot.domain.TarotCard

class TarotRepository {

    private val allCards = listOf(
        // Major Arcana
        TarotCard("The Fool", "New beginnings, spontaneity (YES)", "Recklessness, risk-taking (NO)"),
        TarotCard("The Magician", "Manifestation, resourcefulness (YES)", "Manipulation, poor planning (NO)"),
        TarotCard("The High Priestess", "Intuition, sacred knowledge (YES)", "Secrets, disconnected from intuition (NO)"),
        TarotCard("The Empress", "Femininity, nature, abundance (YES)", "Creative block, dependence on others (NO)"),
        TarotCard("The Emperor", "Authority, structure, solid foundation (YES)", "Domination, excessive control (NO)"),
        TarotCard("The Hierophant", "Spiritual wisdom, tradition (YES)", "Personal beliefs, rebellion (NO)"),
        TarotCard("The Lovers", "Love, harmony, choices (YES)", "Disharmony, imbalance, misalignment (NO)"),
        TarotCard("The Chariot", "Control, willpower, success (YES)", "Lack of control, opposition (NO)"),
        TarotCard("Strength", "Courage, persuasion, compassion (YES)", "Self-doubt, weakness, insecurity (NO)"),
        TarotCard("The Hermit", "Soul-searching, introspection (YES)", "Isolation, loneliness, withdrawal (NO)"),
        TarotCard("Wheel of Fortune", "Good luck, karma, life cycles (YES)", "Bad luck, resistance to change (NO)"),
        TarotCard("Justice", "Justice, fairness, truth (YES)", "Unfairness, lack of accountability (NO)"),
        TarotCard("The Hanged Man", "Pause, surrender, letting go (YES)", "Delays, resistance, stalling (NO)"),
        TarotCard("Death", "Endings, change, transformation (YES)", "Resistance to change, personal transformation (NO)"),
        TarotCard("Temperance", "Balance, moderation, patience (YES)", "Imbalance, excess, lack of long-term vision (NO)"),
        TarotCard("The Devil", "Shadow self, attachment, addiction (YES)", "Releasing limiting beliefs, exploring dark thoughts (NO)"),
        TarotCard("The Tower", "Sudden change, upheaval, chaos (YES)", "Personal transformation, fear of change (NO)"),
        TarotCard("The Star", "Hope, faith, purpose (YES)", "Lack of faith, despair, discouragement (NO)"),
        TarotCard("The Moon", "Illusion, fear, anxiety (YES)", "Release of fear, repressed emotion (NO)"),
        TarotCard("The Sun", "Positivity, fun, warmth, success (YES)", "Inner child, feeling down, overly optimistic (NO)"),
        TarotCard("Judgement", "Judgement, rebirth, inner calling (YES)", "Self-doubt, inner critic, ignoring the call (NO)"),
        TarotCard("The World", "Completion, integration, accomplishment (YES)", "Seeking personal closure, short-cuts (NO)"),

        // Wands
        TarotCard("Ace of Wands", "Inspiration, new opportunities (YES)", "An emerging idea, lack of direction (NO)"),
        TarotCard("Two of Wands", "Future planning, progress (YES)", "Personal goals, inner alignment (NO)"),
        TarotCard("Three of Wands", "Progress, expansion, foresight (YES)", "Playing small, lack of foresight (NO)"),
        TarotCard("Four of Wands", "Celebration, joy, harmony (YES)", "Personal celebration, inner harmony (NO)"),
        TarotCard("Five of Wands", "Conflict, disagreements, competition (YES)", "Inner conflict, conflict avoidance (NO)"),
        TarotCard("Six of Wands", "Success, public recognition (YES)", "Private achievement, personal definition of success (NO)"),
        TarotCard("Seven of Wands", "Challenge, competition, protection (YES)", "Exhaustion, giving up, overwhelmed (NO)"),
        TarotCard("Eight of Wands", "Movement, fast paced change (YES)", "Delays, frustration, resisting change (NO)"),
        TarotCard("Nine of Wands", "Resilience, courage, persistence (YES)", "Inner resources, struggle, paranoia (NO)"),
        TarotCard("Ten of Wands", "Burden, extra responsibility (YES)", "Doing it all, carrying the burden (NO)"),
        TarotCard("Page of Wands", "Inspiration, ideas, discovery (YES)", "Newly-formed ideas, redirecting energy (NO)"),
        TarotCard("Knight of Wands", "Energy, passion, inspired action (YES)", "Passion project, haste, scattered energy (NO)"),
        TarotCard("Queen of Wands", "Courage, confidence, independence (YES)", "Self-respect, self-confidence, introverted (NO)"),
        TarotCard("King of Wands", "Natural-born leader, vision (YES)", "Inner power, dictatorial, overbearing (NO)"),

        // Cups
        TarotCard("Ace of Cups", "Love, new relationships, compassion (YES)", "Self-love, intuition, repressed emotions (NO)"),
        TarotCard("Two of Cups", "Unified love, partnership, mutual attraction (YES)", "Self-love, break-ups, disharmony (NO)"),
        TarotCard("Three of Cups", "Celebration, friendship, creativity (YES)", "Independence, alone time, hardcore partying (NO)"),
        TarotCard("Four of Cups", "Meditation, contemplation, apathy (YES)", "Retreat, withdrawal, checking in for alignment (NO)"),
        TarotCard("Five of Cups", "Regret, failure, disappointment (YES)", "Personal setbacks, self-forgiveness (NO)"),
        TarotCard("Six of Cups", "Revisiting the past, childhood memories (YES)", "Living in the past, forgiveness, lacking playfulness (NO)"),
        TarotCard("Seven of Cups", "Opportunities, choices, wishful thinking (YES)", "Alignment, personal values, overwhelmed by choices (NO)"),
        TarotCard("Eight of Cups", "Disappointment, abandonment, withdrawal (YES)", "Trying one more time, indecision (NO)"),
        TarotCard("Nine of Cups", "Contentment, satisfaction, gratitude (YES)", "Inner happiness, materialism, dissatisfaction (NO)"),
        TarotCard("Ten of Cups", "Divine love, blissful relationships (YES)", "Disconnection, misaligned values, struggling relationships (NO)"),
        TarotCard("Page of Cups", "Creative opportunities, intuitive messages (YES)", "New ideas, doubting intuition, creative blocks (NO)"),
        TarotCard("Knight of Cups", "Creativity, romance, charm (YES)", "Overactive imagination, unrealistic, jealous (NO)"),
        TarotCard("Queen of Cups", "Compassionate, caring, emotionally stable (YES)", "Inner feelings, self-care, co-dependency (NO)"),
        TarotCard("King of Cups", "Emotionally balanced, compassionate (YES)", "Self-compassion, inner balance, moodiness (NO)"),

        // Swords
        TarotCard("Ace of Swords", "Breakthroughs, new ideas, mental clarity (YES)", "Inner clarity, re-thinking an idea, clouded judgement (NO)"),
        TarotCard("Two of Swords", "Difficult decisions, weighing up options (YES)", "Indecision, confusion, information overload (NO)"),
        TarotCard("Three of Swords", "Heartbreak, emotional pain, sorrow (YES)", "Negative self-talk, releasing pain, optimism (NO)"),
        TarotCard("Four of Swords", "Rest, relaxation, meditation (YES)", "Exhaustion, burn-out, deep contemplation (NO)"),
        TarotCard("Five of Swords", "Conflict, disagreements, competition (YES)", "Reconciliation, making amends, past resentment (NO)"),
        TarotCard("Six of Swords", "Transition, change, rite of passage (YES)", "Personal transition, resistance to change, unfinished business (NO)"),
        TarotCard("Seven of Swords", "Betrayal, deception, getting away with something (YES)", "Imposter syndrome, self-deceit, keeping secrets (NO)"),
        TarotCard("Eight of Swords", "Negative thoughts, self-imposed restriction (YES)", "Limiting beliefs, freeing oneself, open to new perspectives (NO)"),
        TarotCard("Nine of Swords", "Anxiety, worry, fear, nightmares (YES)", "Inner turmoil, deep-seated fears, secrets (NO)"),
        TarotCard("Ten of Swords", "Painful endings, deep wounds, betrayal (YES)", "Recovery, regeneration, resisting an inevitable end (NO)"),
        TarotCard("Page of Swords", "New ideas, curiosity, thirst for knowledge (YES)", "Self-expression, all talk and no action, haphazard action (NO)"),
        TarotCard("Knight of Swords", "Ambitious, action-oriented, driven (YES)", "Restless, unfocused, impulsive, burn-out (NO)"),
        TarotCard("Queen of Swords", "Independent, unbiased judgement, clear boundaries (YES)", "Overly-emotional, easily influenced, bitchy (NO)"),
        TarotCard("King of Swords", "Mental clarity, intellectual power, authority (YES)", "Quiet power, inner truth, misuse of power (NO)"),

        // Pentacles
        TarotCard("Ace of Pentacles", "A new financial or career opportunity (YES)", "Lost opportunity, lack of planning and foresight (NO)"),
        TarotCard("Two of Pentacles", "Multiple priorities, time management (YES)", "Over-committed, disorganization, reprioritization (NO)"),
        TarotCard("Three of Pentacles", "Teamwork, collaboration, learning (YES)", "Disharmony, misalignment, working alone (NO)"),
        TarotCard("Four of Pentacles", "Saving money, security, conservatism (YES)", "Over-spending, greed, self-protection (NO)"),
        TarotCard("Five of Pentacles", "Financial loss, poverty, isolation (YES)", "Recovery from financial loss, spiritual poverty (NO)"),
        TarotCard("Six of Pentacles", "Giving, receiving, sharing wealth (YES)", "Self-care, unpaid debts, one-sided charity (NO)"),
        TarotCard("Seven of Pentacles", "Long-term view, sustainable results (YES)", "Lack of long-term vision, limited success (NO)"),
        TarotCard("Eight of Pentacles", "Apprenticeship, repetitive tasks (YES)", "Self-development, perfectionism, misdirected activity (NO)"),
        TarotCard("Nine of Pentacles", "Abundance, luxury, self-sufficiency (YES)", "Self-worth, over-investment in work, hustling (NO)"),
        TarotCard("Ten of Pentacles", "Wealth, financial security, family (YES)", "The dark side of wealth, financial failure or loss (NO)"),
        TarotCard("Page of Pentacles", "Manifestation, financial opportunity (YES)", "Lack of progress, procrastination, learn from failure (NO)"),
        TarotCard("Knight of Pentacles", "Hard work, productivity, routine (YES)", "Self-discipline, boredom, feeling stuck (NO)"),
        TarotCard("Queen of Pentacles", "Nurturing, practical, providing financially (YES)", "Financial independence, self-care, work-home conflict (NO)"),
        TarotCard("King of Pentacles", "Wealth, business, leadership, security (YES)", "Financially inept, obsessed with wealth and status (NO)")
    )

    fun drawRandomCard(): TarotCard {
        val randomCard = allCards.random()
        val isUpright = (0..1).random() == 1
        return randomCard.copy(isUpright = isUpright)
    }
}
