update
    ACTIVACIONBENEFICIOS
set
    activar = 'no',
    observacion = '70'
where
    IdActivacion = @i_IdActivacion
    and ACTIVACIONBENEFICIOS.tipo = 'madre'
    and observacion = '000'
    and activar = 'si'
    and (
        select
            count(Id)
        from
            BJACENTRAL..CorresponsabilidadMadres
        where
            ACTIVACIONBENEFICIOS.Id = IdMadre
            and estadoregistro != 2
            AND IdTipoSalidaMadre in (1, 2, 4, 5, 6, 7)
        ) > 1
    and 
     not EXISTS (    SELECT          1
        FROM
            BJACENTRAL..Menores M
        WHERE id in (       select idmenor
                from
                    bjacentral..gruposfamiliares
                where
                    ACTIVACIONBENEFICIOS.IdFamilia = idfamilia
                    and estadoregistro != 2
                    )
                )
    and (        select           m.IdTipoSalidaMadre        from            bjacentral..corresponsabilidadmadres m
        where            M.EstadoRegistro != 2            AND m.id = ACTIVACIONBENEFICIOS.IdCorresponsabilidad    ) not in(4, 5)
    and dateadd(  year,  2,( select       m.fechaultimoparto            from                BJACENTRAL..CorresponsabilidadMadres M
            where                M.EstadoRegistro != 2                AND IdTipoSalidaMadre in (1, 2, 4, 5, 6, 7)
                AND (  m.FechaUltimoParto != '1900-01-01'        and m.FechaUltimoParto is not null      and m.fechaultimoparto != m.fechainscripcion
                    AND M.FechaUltimaMenstruacion < M.FechaUltimoParto   )
                and m.idmadre = ACTIVACIONBENEFICIOS.Id
                and ACTIVACIONBENEFICIOS.IdCorresponsabilidad = m.id
        )
        ) > (
                select
                    (m.fechaultimamenstruacion)
                from
                    BJACENTRAL..CorresponsabilidadMadres M
                where
                    m.idmadre = ACTIVACIONBENEFICIOS.Id
                    and M.EstadoRegistro != 2
                    AND ACTIVACIONBENEFICIOS.IdCorresponsabilidad = Id
                    AND IdTipoSalidaMadre in (1, 2, 4, 5, 6, 7)
    )
    and idcontrol in (
          select cm.id  from controlMenores cm on cm.id=idcontrol 
          where cm.fechaControlReal <= '2021-09-30'
      )


