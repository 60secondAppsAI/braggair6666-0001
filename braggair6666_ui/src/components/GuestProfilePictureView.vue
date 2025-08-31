<template> 


    <div>
        <div class="row card-container">
            <div class="col guestProfile-card" v-for="guestProfile in guestProfiles" :key="guestProfile.guestProfileId">
                <div class="guestProfile-info">
                
                         <div class="guestProfile-image">
                            <img :src="require('@/assets/a01.png')" alt="GuestProfile image" class="guestProfile-img" />
                        </div>

        		<div class="guestProfile-name"><a :href="'#guestProfile/' +  guestProfile.guestProfileId"  target="_blank" class="guestProfile-link">{{ guestProfile.dateOfBirth }}</a></div>
		  	        		<div class="guestProfile-detail">{{ guestProfile.governmentId }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        guestProfiles: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.guestProfile-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.guestProfile-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.guestProfile-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.guestProfile-info {
    margin-top: 0px;
}

.guestProfile-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.guestProfile-details p {
    margin-top: 0px;
    text-align: left;
}

.guestProfile-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.guestProfile-image {
	height: 200px;

}

.guestProfile-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
