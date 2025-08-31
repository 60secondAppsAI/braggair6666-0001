<template> 


    <div>
        <div class="row card-container">
            <div class="col communication-card" v-for="communication in communications" :key="communication.communicationId">
                <div class="communication-info">
                
                         <div class="communication-image">
                            <img :src="require('@/assets/a01.png')" alt="Communication image" class="communication-img" />
                        </div>

        		<div class="communication-name"><a :href="'#communication/' +  communication.communicationId"  target="_blank" class="communication-link">{{ communication.senderId }}</a></div>
		  	        		<div class="communication-detail">{{ communication.receiverId }}</div>
	        		<div class="communication-detail">{{ communication.message }}</div>
	        		<div class="communication-detail">{{ communication.sentDate }}</div>
	  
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
        communications: Array,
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

.communication-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.communication-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.communication-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.communication-info {
    margin-top: 0px;
}

.communication-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.communication-details p {
    margin-top: 0px;
    text-align: left;
}

.communication-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.communication-image {
	height: 200px;

}

.communication-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
