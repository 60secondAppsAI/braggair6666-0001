
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Guest Profiles</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalGuestProfiles = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalGuestProfiles">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add GuestProfile</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="GuestProfileId" type="text" placeholder="Enter GuestProfileId" v-model="guestProfileToAdd.guestProfileId"></base-input>
  <base-input label="DateOfBirth" type="text" placeholder="Enter DateOfBirth" v-model="guestProfileToAdd.dateOfBirth"></base-input>
  <base-input label="GovernmentId" type="text" placeholder="Enter GovernmentId" v-model="guestProfileToAdd.governmentId"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">GuestProfiles</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="guestProfiles" :row-key="record => record.GuestProfileId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="guestProfileId" slot-scope="dataIndex">
	              	<router-link  :to="`/guestProfile/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <GuestProfilePictureView :guestProfiles="guestProfiles" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import GuestProfileService from "../services/GuestProfileService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import GuestProfilePictureView from './GuestProfilePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const guestProfilesColumns = [
  "guestProfileId",
  "guestProfileId"
]

export default {
  props: {
    guestProfiles: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    GuestProfilePictureView
  },

  data() {
    return {
      modalGuestProfiles: false,
        isTableView: false,

      columns: [
        {
          title: 'Guest Profile Id',
		dataIndex: 'guestProfileId',
          visible: true,
          scopedSlots: { customRender: 'guestProfileId' },
          sorter: true
          //sorter: (a, b) => a.guestProfileId - b.guestProfileId,
          //sorter: (a, b) => a.guestProfileId.localeCompare(b.guestProfileId),
        },
        {
          title: 'Date Of Birth',
		dataIndex: 'dateOfBirth',
          visible: true,
          scopedSlots: { customRender: 'dateOfBirth' },
          sorter: true
          //sorter: (a, b) => a.dateOfBirth - b.dateOfBirth,
          //sorter: (a, b) => a.dateOfBirth.localeCompare(b.dateOfBirth),
        },
        {
          title: 'Government Id',
		dataIndex: 'governmentId',
          visible: true,
          scopedSlots: { customRender: 'governmentId' },
          sorter: true
          //sorter: (a, b) => a.governmentId - b.governmentId,
          //sorter: (a, b) => a.governmentId.localeCompare(b.governmentId),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} guestProfiles`,
			},

			guestProfiles: [],
			guestProfileToAdd: {},

			guestProfilesTable: {
				columns: [...guestProfilesColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'guestProfileId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForGuestProfilesChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderGuestProfilesTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let guestProfilesTableData = [];
			for (let i = 0; i < this.guestProfiles.length; i++) {
				guestProfilesTableData.push({
					id: i,
					guestProfileId: this.guestProfiles[i].guestProfileId,
					guestProfileId: this.guestProfiles[i].guestProfileId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-guest-profiles', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToPropertyDetail(id) {
	      this.$router.push({ name: 'PropertyDetail', params: { propertyId: id.toString() }})
	    },
	    routingToHostDetail(id) {
	      this.$router.push({ name: 'HostDetail', params: { hostId: id.toString() }})
	    },
	    routingToGuestDetail(id) {
	      this.$router.push({ name: 'GuestDetail', params: { guestId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToPhotoDetail(id) {
	      this.$router.push({ name: 'PhotoDetail', params: { photoId: id.toString() }})
	    },
	    routingToLocationDetail(id) {
	      this.$router.push({ name: 'LocationDetail', params: { locationId: id.toString() }})
	    },
	    routingToCancellationPolicyDetail(id) {
	      this.$router.push({ name: 'CancellationPolicyDetail', params: { cancellationPolicyId: id.toString() }})
	    },
	    routingToCalendarDetail(id) {
	      this.$router.push({ name: 'CalendarDetail', params: { calendarId: id.toString() }})
	    },
	    routingToGuestProfileDetail(id) {
	      this.$router.push({ name: 'GuestProfileDetail', params: { guestProfileId: id.toString() }})
	    },
	    routingToHostProfileDetail(id) {
	      this.$router.push({ name: 'HostProfileDetail', params: { hostProfileId: id.toString() }})
	    },
	    routingToComplaintDetail(id) {
	      this.$router.push({ name: 'ComplaintDetail', params: { complaintId: id.toString() }})
	    },
	    routingToCommunicationDetail(id) {
	      this.$router.push({ name: 'CommunicationDetail', params: { communicationId: id.toString() }})
	    },
	    routingToPromotionDetail(id) {
	      this.$router.push({ name: 'PromotionDetail', params: { promotionId: id.toString() }})
	    },
	    routingToCategoryDetail(id) {
	      this.$router.push({ name: 'CategoryDetail', params: { categoryId: id.toString() }})
	    },
	    routingToTransactionDetail(id) {
	      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
	    },
	    routingToInquiryDetail(id) {
	      this.$router.push({ name: 'InquiryDetail', params: { inquiryId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalGuestProfiles = false;
	
	      const currentDate = new Date().getTime();
	      this.guestProfileToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.guestProfileToAdd);
	      console.log(jsonData);
	      
	      const res = await GuestProfileService.addGuestProfile(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderGuestProfilesTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.guestProfile-link {
	color: #11ba81;
}

</style>
