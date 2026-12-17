
package com.demeus.factory;

import static org.junit.jupiter.api.Assertions.*;

import com.demeus.model.Artifact;
import com.demeus.model.ArtifactCategory;
import com.demeus.model.Condition;
import com.demeus.model.Painting;
import com.demeus.model.Sculpture;
import com.demeus.model.Coin;
import com.demeus.model.BasicArtifact;

import org.junit.jupiter.api.Test;

class ArtifactFactoryTest {

    private final ArtifactFactory factory = new ArtifactFactory();

    @Test
    void createsPainting() {
        Artifact artifact = factory.create(
                "A1", "Historical Painting",
                ArtifactCategory.PAINTING,
                "Lahore", "Mughal", 1700,
                "Old painting", Condition.GOOD_STABLE
        );

        assertInstanceOf(Painting.class, artifact);
    }

    @Test
    void createsSculpture() {
        Artifact artifact = factory.create(
                "A2", "Stone Sculpture",
                ArtifactCategory.SCULPTURE,
                "Taxila", "Gandhara", 500,
                "Stone sculpture", Condition.MINOR_DAMAGE
        );

        assertInstanceOf(Sculpture.class, artifact);
    }

    @Test
    void createsCoin() {
        Artifact artifact = factory.create(
                "A3", "Ancient Coin",
                ArtifactCategory.COIN,
                "Sindh", "Ancient", 1000,
                "Old coin", Condition.GOOD_STABLE
        );

        assertInstanceOf(Coin.class, artifact);
    }

    @Test
    void createsBasicArtifactForPottery() {
        Artifact artifact = factory.create(
                "A4", "Clay Pot",
                ArtifactCategory.POTTERY,
                "Multan", "Ancient", 1200,
                "Clay pot", Condition.DAMAGED
        );

        assertInstanceOf(BasicArtifact.class, artifact);
    }

    @Test
    void createsBasicArtifactForManuscript() {
        Artifact artifact = factory.create(
                "A5", "Old Manuscript",
                ArtifactCategory.MANUSCRIPT,
                "Baghdad", "Medieval", 1100,
                "Old manuscript", Condition.CRITICAL
        );

        assertInstanceOf(BasicArtifact.class, artifact);
    }
}
Get-Content .\src\test\java\com\demeus\ui\ArtifactFactoryTest.java