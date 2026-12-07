package org.example

import spock.lang.Specification

class ExceptionCheckSpec extends Specification {

    ExceptionChecker exceptionChecker ;

    def setup(){
        exceptionChecker = new ExceptionChecker();
    }
    def "should throw exception"(){
        when:
        exceptionChecker.check(5);
        then:
        def exception = thrown(ArithmeticException);
//        thrown(IllegalArgumentException);
        exception.message == "sorry ! not your fault"
    }
}
