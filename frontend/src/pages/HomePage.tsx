import Hero from "../components/home/Hero";
import HospitalStats from "../components/home/HospitalStats";
import Specializations from "../components/home/SpecializationSection";
import TopDoctors from "../components/home/TopDoctors";
import WhyChooseUs from "../components/home/WhyChooseUs";
import HealthPackages from "../components/home/HealthPackages";
import Testimonials from "../components/home/Testimonials";
import FAQ from "../components/home/FAQ";
import EmergencyBanner from "../components/home/EmergencyBanner";

const HomePage = () => {

    return (

        <>

            <Hero />

            <HospitalStats />

            <Specializations />

            <TopDoctors />

            <WhyChooseUs />

            <HealthPackages />

            <Testimonials />

            <FAQ />

            <EmergencyBanner />

        </>

    );

};

export default HomePage;