import request from '@/utils/request';
import { AxiosPromise } from 'axios';

// 企业统计
export function getHomeStatisticsEnt(): AxiosPromise<any> {
  return request({
    url: '/homeStatistics/ent',
    method: 'get'
  });
}

// 园区统计
export function getHomeStatisticsGov(): AxiosPromise<any> {
  return request({
    url: '/homeStatistics/gov',
    method: 'get'
  });
}
