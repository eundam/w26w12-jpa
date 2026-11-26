package kr.ac.kumoh.s2025115347.w26w12jpa.repository

import kr.ac.kumoh.s2025115347.w26w12jpa.domain.Player
import java.util.*

interface PlayerRepository {
    fun save(player: Player): Player
    fun findById(id: UUID): Player?
    fun findAll(): List<Player>
    fun findAllByUserId(userId: UUID): List<Player>
    fun deleteById(id: UUID): Boolean
}