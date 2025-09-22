package com.movieverse.common.mapper

interface MovieDetailMapper<Domain, Entity> {
    fun mapToDomain(dto: Entity): Domain
}