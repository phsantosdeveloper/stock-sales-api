package pedro.dev.stock_sales.handler;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class StandardError {
    private Instant moment;
    private Integer status;
    private String error;
    private String message;
    private String path;
}
