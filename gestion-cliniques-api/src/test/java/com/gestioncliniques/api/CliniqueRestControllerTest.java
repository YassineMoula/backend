package com.gestioncliniques.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class CliniqueRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createsClinicAndReturnsItsType() throws Exception {
        mockMvc.perform(post("/api/cliniques")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "nomClinique": "Clinique de test",
                                  "adresse": "1 rue du Test, Lyon",
                                  "telephone": "0400000000",
                                  "dateCreation": "2024-01-15",
                                  "typeClinique": {"idtype": 1}
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.idClinique").isNumber())
                .andExpect(jsonPath("$.typeClinique.idtype").value(1));
    }

    @Test
    void rejectsDeletingATypeThatIsStillUsed() throws Exception {
        mockMvc.perform(delete("/api/types-cliniques/1"))
                .andExpect(status().isConflict());
    }

    @Test
    void searchesClinicsByNameWithoutCaseSensitivity() throws Exception {
        mockMvc.perform(get("/api/cliniques/recherche").param("nom", "PARC"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nomClinique").value("Clinique du Parc"));
    }
}
