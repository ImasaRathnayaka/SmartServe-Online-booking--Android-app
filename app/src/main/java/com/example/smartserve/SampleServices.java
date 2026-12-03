package com.example.smartserve;

import com.example.smartserve.model.ServiceItem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SampleServices {

    public static List<ServiceItem> getAllServices() {
        List<ServiceItem> list = new ArrayList<>();
        List<String> standardSlots = Arrays.asList("09:00 AM", "10:30 AM", "01:30 PM", "03:30 PM");


        list.add(new ServiceItem("G1", "Divisional Secretariat Appointment", "Government",
                "Divisional Secretariat", "Divisional Secretariat Office", "Public Service", standardSlots));
        list.add(new ServiceItem("G2", "Government Hospital OPD Clinic", "Government",
                "Government Hospital", "General / Base Hospital", "Public Healthcare", standardSlots));
        list.add(new ServiceItem("G3", "Passport Service Slot", "Government",
                "Passport", "Immigration & Emigration Counter", "Standard Fee", standardSlots));
        list.add(new ServiceItem("G4", "Grama Niladhari Certificate Service", "Government",
                "Grama Niladhari", "Local Grama Niladhari Division", "Public Service", standardSlots));


        list.add(new ServiceItem("P1", "Private Hospital Specialist Consultation", "Private",
                "Private Hospital / Clinic", "City Care Clinic", "LKR 2,500", standardSlots));
        list.add(new ServiceItem("P2", "Salon & Grooming Appointment", "Private",
                "Salon", "Style Studio", "LKR 1,800", standardSlots));
        list.add(new ServiceItem("P3", "Tuition & Subject Coaching Session", "Private",
                "Education & Tuition", "BrightMind Academy", "LKR 1,500", standardSlots));
        list.add(new ServiceItem("P4", "Electrical Inspection & Repair", "Private",
                "Electrical", "VoltCare Services", "LKR 2,000", standardSlots));

        return list;
    }
}