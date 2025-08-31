<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <guestProfile-table
            v-if="guestProfiles && guestProfiles.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:guestProfiles="guestProfiles"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-guest-profiles="getAllGuestProfiles"
             >

            </guestProfile-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import GuestProfileTable from "@/components/GuestProfileTable";
import GuestProfileService from "../services/GuestProfileService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    GuestProfileTable,
  },
  data() {
    return {
      guestProfiles: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllGuestProfiles(sortBy='guestProfileId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await GuestProfileService.getAllGuestProfiles(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.guestProfiles.length) {
					this.guestProfiles = response.data.guestProfiles;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching guestProfiles:", error);
        }
        
      } catch (error) {
        console.error("Error fetching guestProfile details:", error);
      }
    },
  },
  mounted() {
    this.getAllGuestProfiles();
  },
  created() {
    this.$root.$on('searchQueryForGuestProfilesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllGuestProfiles();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllGuestProfiles('guestProfileId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
