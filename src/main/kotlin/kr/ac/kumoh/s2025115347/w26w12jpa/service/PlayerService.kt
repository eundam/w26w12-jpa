package kr.ac.kumoh.s2025115347.w26w12jpa.service

import kr.ac.kumoh.s2025115347.w26w12jpa.dto.CreatePlayerRequest
import kr.ac.kumoh.s2025115347.w26w12jpa.dto.PlayerResponse
import kr.ac.kumoh.s2025115347.w26w12jpa.dto.UpdatePlayerRequest
import kr.ac.kumoh.s2025115347.w26w12jpa.repository.PlayerRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
@Transactional(readOnly = true)
class PlayerService(
    private val playerRepository: PlayerRepository
) {
    @Transactional
    fun createPlayer(request: CreatePlayerRequest): PlayerResponse {
        val saved = playerRepository.save(request.toEntity())
        return PlayerResponse.from(saved)
    }

    fun getPlayer(id: UUID): PlayerResponse {
        val player = playerRepository.findById(id)
            ?: throw NoSuchElementException("해당 ID의 선수를 찾을 수 없습니다: $id")
        return PlayerResponse.from(player)
    }

    fun getAllPlayers(): List<PlayerResponse> =
        playerRepository.findAll().map(PlayerResponse::from)

    @Transactional
    fun updatePlayer(id: UUID, request: UpdatePlayerRequest): PlayerResponse {
        val existing = playerRepository.findById(id)
            ?: throw NoSuchElementException("해당 ID의 선수를 찾을 수 없습니다: $id")

        existing.name = request.name
        existing.team = request.team
        existing.position = request.position
        existing.rating = request.rating
        existing.report = request.report

        return PlayerResponse.from(playerRepository.save(existing))
    }

    @Transactional
    fun deletePlayer(id: UUID) {
        if (!playerRepository.deleteById(id)) {
            throw NoSuchElementException("삭제할 선수를 찾을 수 없습니다: $id")
        }
    }
}