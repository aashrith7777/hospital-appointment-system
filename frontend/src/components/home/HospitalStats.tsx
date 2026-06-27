import {
    FaHospital,
    FaUserMd,
    FaUsers,
    FaAward
} from "react-icons/fa";

import "./HospitalStats.css";

const stats = [

    {

        icon:<FaUserMd/>,

        number:"50+",

        label:"Expert Doctors"

    },

    {

        icon:<FaHospital/>,

        number:"20+",

        label:"Departments"

    },

    {

        icon:<FaUsers/>,

        number:"10,000+",

        label:"Happy Patients"

    },

    {

        icon:<FaAward/>,

        number:"15+",

        label:"Years Experience"

    }

];

const HospitalStats=()=>{

    return(

        <section className="hospital-stats">

            <div className="container">

                <div className="row">

                    {

                        stats.map((item,index)=>(

                            <div
                                key={index}
                                className="col-lg-3 col-md-6 mb-4"
                            >

                                <div className="stat-card">

                                    <div className="stat-icon">

                                        {item.icon}

                                    </div>

                                    <h2>

                                        {item.number}

                                    </h2>

                                    <p>

                                        {item.label}

                                    </p>

                                </div>

                            </div>

                        ))

                    }

                </div>

            </div>

        </section>

    );

};

export default HospitalStats;