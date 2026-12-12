package dev.aj.crypto_java.utils;

import org.assertj.core.api.InstanceOfAssertFactories;
import org.junit.jupiter.api.Test;

import java.util.List;

import static dev.aj.crypto_java.utils.HashingHelper.HashingAlgorithm.SHA256;
import static dev.aj.crypto_java.utils.HashingHelper.HashingAlgorithm.SHA384;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class HashUtilsTest {

    private static final String HELLO_WORLD = "Hello, World!";
    private static final String MY_WORLD = "My World!";
    private static final String YOUR_WORLD = "Your World!";

    private static final String HELLO_WORLD_SHA256_HASH = "DFFD6021BB2BD5B0AF676290809EC3A53191DD81C7F70A4B28688A362182986F";
    private static final String MY_WORLD_SHA256_HASH = "1AC0F41D0236C16D34B4CB3AAE68F86479E27639BF5F3319F9877A5E8FB90C9A";
    private static final String YOUR_WORLD_SHA256_HASH = "D11CF14F35D21FC10ED6EC5B6A727A37AD8F7675E7319DF115D0CF711BD4276B";

    private static final String HELLO_WORLD_SHA384_HASH = "5485CC9B3365B4305DFB4E8337E0A598A574F8242BF17289E0DD6C20A3CD44A089DE16AB4AB308F63E44B1170EB5F515";

    @Test
    void testHashesUsingSHA256() {
        String actualHash = HashingHelper.hash(SHA256, HELLO_WORLD);

        assertAll(
                () -> assertEquals(HELLO_WORLD_SHA256_HASH, actualHash),
                () -> assertEquals(256 / 4, actualHash.length())
        );
    }

    @Test
    void hashWithInvalidAlgorithm() {
        String actualHash = HashingHelper.hash(SHA384, HELLO_WORLD);

        assertAll(
                () -> assertNotEquals(HELLO_WORLD_SHA256_HASH, actualHash),
                () -> assertEquals(384 / 4, actualHash.length()),
                () -> assertEquals(HELLO_WORLD_SHA384_HASH, actualHash)
        );
    }

    @Test
    void testIndividualHashesInArray() {

        List<String> actualHashes = HashingHelper.getIndividualHashes(SHA256, HELLO_WORLD, MY_WORLD, YOUR_WORLD);

        assertAll(
                () -> assertThat(actualHashes)
                        .asInstanceOf(InstanceOfAssertFactories.list(String.class))
                        .hasSize(3)
                        .containsExactly(
                                HELLO_WORLD_SHA256_HASH,
                                MY_WORLD_SHA256_HASH,
                                YOUR_WORLD_SHA256_HASH
                        )
        );

    }

}