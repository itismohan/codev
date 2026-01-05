package contracts

import org.springframework.cloud.contract.spec.Contract

Contract.make {
    request {
        method 'GET'
        url '/greet'
    }
    response {
        status 200
        body(
            value: "Hello, World!"
        )
        headers {
            contentType(applicationJson())
        }
    }
}
