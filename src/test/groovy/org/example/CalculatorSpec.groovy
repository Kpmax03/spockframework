package org.example

import spock.lang.Specification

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
}
