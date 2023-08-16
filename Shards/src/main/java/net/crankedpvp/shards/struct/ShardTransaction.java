package net.crankedpvp.shards.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
public class ShardTransaction implements Serializable {
    private UUID buyer;
    private double price;
    private long time;
    private String itemName;
}
