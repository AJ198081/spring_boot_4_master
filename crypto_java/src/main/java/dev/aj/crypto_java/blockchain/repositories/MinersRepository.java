package dev.aj.crypto_java.blockchain.repositories;

import dev.aj.crypto_java.blockchain.model.Miner;
import org.springframework.data.repository.ListCrudRepository;

public interface MinersRepository extends ListCrudRepository<Miner, Long> {
}
