package com.example.scarpe.negozio;

import org.modelmapper.Converter;
import org.modelmapper.ModelMapper; // Questo import è fondamentale
import org.modelmapper.PropertyMap;
import org.modelmapper.spi.MappingContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.scarpe.negozio.Entity.ArticoliEntity;
import com.example.scarpe.negozio.dto.ArticoliDto;

@Configuration
public class ModelMapperConfig { 

    @Bean
    public ModelMapper modelMapper() {
 
        ModelMapper modelMapper = new ModelMapper(); 

        modelMapper.getConfiguration().setSkipNullEnabled(true);

        // Mapping specifico per Articoli
        modelMapper.addMappings(new PropertyMap<ArticoliEntity, ArticoliDto>() {
            @Override
            protected void configure() {
                // Assicurati che getId_art() esiste in ArticoliEntity 
                // e setId_art() esiste in ArticoliDto
            	map().setIdArt(source.getIdArt());
            }
        });

        // Aggiungi il convertitore globale per le stringhe
        modelMapper.addConverter(stringTrimConverter);
        
        return modelMapper;
    }

    // Convertitore per pulire gli spazi dalle stringhe (Trim)
    Converter<String, String> stringTrimConverter = new Converter<String, String>() {
        @Override
        public String convert(MappingContext<String, String> context) {
            return context.getSource() == null ? "" : context.getSource().trim();
        }
    };
}