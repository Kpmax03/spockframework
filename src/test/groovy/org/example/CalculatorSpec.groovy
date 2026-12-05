package org.example

import spock.lang.Specification
import spock.lang.Unroll

class CalculatorSpec extends Specification{

    def "should add two numbers"(){
        given:
        def calculator = new Calculator();
        when:
        def result = calculator.add(10,20);
        then :
        result==30
    }

    def "should subtract two number"(){
        given:
        def calculator = new Calculator();
        when:
        def res =calculator.subtract(20,10);
        then :
        res==10
    }

    def "should multiply "(){
        given:
        def calculator = new Calculator();
        when:
        def res = calculator.multiply(5,5);
        then :
        res == 25
    }

    //expect
    def "should add two number with expect block"(){
        expect:
        new Calculator().add(5,10) == 15
    }

    @Unroll
    def "should add #a #b with expected with #expected  testcase at one time"(){
        expect:
        new Calculator().add(a,b)==expected
        where:
        a | b || expected
        1 | 2 || 3
        2 | 5  || 7
        5 | 10  || 15
        5   | 5   || 10
        2   | 8   || 10
        100 | 200 || 300
        0   | 0   || 0
    }

    @Unroll
    def "should subtract (#a,#b) with expected res= #expected multiple testcases "(){
        given:
        def calculator = new Calculator();
        when:
        def res = calculator.subtract(a,b);
        then:
        res==expected
        where:
        a|b||expected
        5|1||4
        99|98||1
        50|43||7
        10|8||2
        11|9||2
    }
}
