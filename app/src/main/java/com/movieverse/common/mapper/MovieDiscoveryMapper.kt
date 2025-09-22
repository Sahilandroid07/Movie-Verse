package com.movieverse.common.mapper

interface MovieDiscoveryMapper<Domain, Entity> {
    fun mapToDomain(dto: Entity): Domain
}