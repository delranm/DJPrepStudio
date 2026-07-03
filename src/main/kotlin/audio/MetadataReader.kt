package com.michel.djprepstudio.audio

import com.michel.djprepstudio.model.Track
import org.jaudiotagger.audio.AudioFileIO
import org.jaudiotagger.tag.FieldKey
import java.nio.file.Path

class MetadataReader {

    fun read(file: Path): Track {

        val audioFile = AudioFileIO.read(file.toFile())

        val tag = audioFile.tag

        return Track(

            file = file,

            artist = tag?.getFirst(FieldKey.ARTIST) ?: "",

            title = tag?.getFirst(FieldKey.TITLE) ?: "",

            album = tag?.getFirst(FieldKey.ALBUM) ?: "",

            genre = tag?.getFirst(FieldKey.GENRE) ?: "",

            year = tag?.getFirst(FieldKey.YEAR) ?: "",

            duration = audioFile.audioHeader.trackLength.toLong() * 1000,

            bitRate = audioFile.audioHeader.bitRateAsNumber.toInt(),

            sampleRate = audioFile.audioHeader.sampleRateAsNumber
        )
    }
}