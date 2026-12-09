package Entities

import androidx.room.Embedded
import androidx.room.Relation

data class ChatMessages(
    @Embedded val chat: ChatEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "chatId"
    )
    val messages: List<MessageEntity>
)