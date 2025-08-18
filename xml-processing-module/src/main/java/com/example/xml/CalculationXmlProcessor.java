package com.example.xml;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.StringWriter;
import org.springframework.stereotype.Component;

@Component
public class CalculationXmlProcessor {
    
    public String toXml(CalculationResult result) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(CalculationResult.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        
        StringWriter writer = new StringWriter();
        marshaller.marshal(result, writer);
        return writer.toString();
    }
    
    @XmlRootElement(name = "calculation")
    public static class CalculationResult {
        private double operand1;
        private double operand2;
        private String operation;
        private double result;
        
        @XmlElement
        public double getOperand1() { return operand1; }
        public void setOperand1(double operand1) { this.operand1 = operand1; }
        
        @XmlElement
        public double getOperand2() { return operand2; }
        public void setOperand2(double operand2) { this.operand2 = operand2; }
        
        @XmlElement
        public String getOperation() { return operation; }
        public void setOperation(String operation) { this.operation = operation; }
        
        @XmlElement
        public double getResult() { return result; }
        public void setResult(double result) { this.result = result; }
    }
}
