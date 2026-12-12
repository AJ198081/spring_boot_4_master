package dev.aj.crypto_java.utils;

import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.InstanceOfAssertFactories;
import org.junit.jupiter.api.Test;

import java.util.List;

import static dev.aj.crypto_java.utils.HashingHelper.HashingAlgorithm.SHA256;
import static dev.aj.crypto_java.utils.HashingHelper.HashingAlgorithm.SHA384;
import static dev.aj.crypto_java.utils.HashingHelper.HashingAlgorithm.SHA512;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Slf4j
class HashUtilsTest {

    private static final String HELLO_WORLD = "Hello, World!";
    private static final String MY_WORLD = "My World!";
    private static final String YOUR_WORLD = "Your World!";

    private static final String HELLO_WORLD_SHA256_HASH = "DFFD6021BB2BD5B0AF676290809EC3A53191DD81C7F70A4B28688A362182986F";
    private static final String MY_WORLD_SHA256_HASH = "1AC0F41D0236C16D34B4CB3AAE68F86479E27639BF5F3319F9877A5E8FB90C9A";
    private static final String YOUR_WORLD_SHA256_HASH = "D11CF14F35D21FC10ED6EC5B6A727A37AD8F7675E7319DF115D0CF711BD4276B";

    private static final String HELLO_WORLD_SHA384_HASH = "5485CC9B3365B4305DFB4E8337E0A598A574F8242BF17289E0DD6C20A3CD44A089DE16AB4AB308F63E44B1170EB5F515";

    private static final String HELLO_WORLD_SHA512_HASH = "374D794A95CDCFD8B35993185FEF9BA368F160D8DAF432D08BA9F1ED1E5ABE6CC69291E0FA2FE0006A52570EF18C19DEF4E617C33CE52EF0A6E5FBE318CB0387";
    public static final int DIFFICULTY = 6;

    @Test
    void testHashesUsingSHA256() {
        String actualHash = HashingHelper.hash(SHA256, HELLO_WORLD);

        assertAll(
                () -> assertEquals(HELLO_WORLD_SHA256_HASH, actualHash),
                () -> assertEquals(256 / 4, actualHash.length())
        );
    }

    @Test
    void hashWithSHA384Algorithm() {
        String actualHash = HashingHelper.hash(SHA384, HELLO_WORLD);

        assertAll(
                () -> assertEquals(384 / 4, actualHash.length()),
                () -> assertEquals(HELLO_WORLD_SHA384_HASH, actualHash),
                () -> assertNotEquals(HELLO_WORLD_SHA256_HASH, actualHash)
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

    @Test
    void testHashesUsingSHA512() {
        String actualHash = HashingHelper.hash(SHA512, HELLO_WORLD);

        assertAll(
                () -> assertEquals(HELLO_WORLD_SHA512_HASH, actualHash),
                () -> assertEquals(512 / 4, actualHash.length())
        );
    }

    @Test
    void testHashLowerThan() {

        String myBlock = "It is just random value of block headers, which will have the Nonce added to it";

        String targetHash = "0".repeat(DIFFICULTY).concat("F".repeat(64 - DIFFICULTY));

        String validHash = HashingHelper.findHashLowerThan(SHA256, targetHash, myBlock);

        log.info("Target hash: {}", targetHash);
        log.info("Valid hash: {}", validHash);

        assertAll(
                () -> assertNotNull(validHash),
                () -> assertEquals(64, validHash.length())
        );

    }
}
